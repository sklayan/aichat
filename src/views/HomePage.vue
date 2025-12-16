<template>
  <div class="home-page">
    <h1 class="title">AI 脑筋急转弯</h1>
    <a-button type="primary" size="large" class="start-button" @click="startGame">
      开始游戏
    </a-button>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router';

const router = useRouter();

const startGame = () => {
  router.push('/chat');
};
</script>

<style scoped>
.home-page {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  background-color: #f5f5f5;
}

.title {
  font-size: 48px;
  font-weight: 600;
  margin-bottom: 80px;
  color: #333;
}

.start-button {
  width: 460px;
  height: 120px;
  font-size: 32px;
  border-radius: 60px;
}
</style>
