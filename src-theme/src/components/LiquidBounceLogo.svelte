<script lang="ts">
    export let width = "261.263px";
    export let height = "98px";
    export let badgeFill = "var(--accent-color)";
    export let badgeTextFill = "var(--text-color)";
    export let badgeGroupClass = "";
</script>

<svg
    class="liquidbounce-logo"
    xmlns="http://www.w3.org/2000/svg"
    viewBox="0 0 261.263 98"
    aria-hidden="true"
    style={`width: ${width}; height: ${height};`}
>
    <defs>
        <slot name="defs" />
    </defs>

    <text x="0" y="56" fill="#ffffff" font-family="Inter, sans-serif" font-weight="900" font-size="52">Banana</text>

    <g class={badgeGroupClass}>
        <path
            d="M90.05,45.9a7.618,7.618,0,0,1,7.428-6.726h96.054a6,6,0,0,1,6.09,6.726L197.8,64.255a7.619,7.619,0,0,1-7.428,6.726H94.314a6,6,0,0,1-6.09-6.726Z"
            transform="translate(-57 27.02)"
            fill={badgeFill}
        />
        <text x="87" y="87" fill={badgeTextFill} font-family="Inter, sans-serif" font-weight="500" font-size="13" text-anchor="middle">Client</text>
    </g>
</svg>

<style>
    .liquidbounce-logo {
        display: block;
        flex: 0 0 auto;
        overflow: visible;
    }
</style>
