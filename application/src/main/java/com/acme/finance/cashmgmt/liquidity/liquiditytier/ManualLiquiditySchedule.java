package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a manual liquidity schedule and its current status. */
public final class ManualLiquiditySchedule {
    private String code;
    private final String title;
    private final double ceiling;
    private final int retries;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private String timezone;
    private final int windowDays;
    private ManualLiquidityScheduleStatus status;

    public ManualLiquiditySchedule(
            String code,
            String title,
            double ceiling,
            int retries,
            Map<String, String> attributes,
            int tenorDays,
            String timezone,
            int windowDays,
            ManualLiquidityScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.retries = retries;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.timezone = timezone;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ManualLiquidityScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLiquidityScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualLiquidityScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualLiquidityScheduleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualLiquidityScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual liquidity schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedValue() {
        return Math.round((ceiling + (double) retries) * 100.0) / 100.0;
    }

    public ManualLiquiditySchedule copy() {
        return new ManualLiquiditySchedule(
                code,
                title,
                ceiling,
                retries,
                attributes,
                tenorDays,
                timezone,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
