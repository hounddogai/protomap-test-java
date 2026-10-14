package com.acme.finance.fpna.driver.overrideitem;

/** How screens and exports show a driver plan. */
public record DriverPlanView(
        String code,
        String titleText,
        String channelText,
        String archived,
        String segment,
        String attemptsText,
        String timezoneText,
        String marginText,
        String ceiling,
        String statusLabel) {}
