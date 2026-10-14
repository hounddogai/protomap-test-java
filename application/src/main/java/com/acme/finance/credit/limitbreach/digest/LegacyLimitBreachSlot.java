package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;

/** A legacy limit breach slot as the limit breach team keeps it. */
public final class LegacyLimitBreachSlot {
    private String code;
    private final String name;
    private String summary;
    private int createdAt;
    private final int windowDays;
    private String locale;
    private final String description;
    private final String label;
    private LegacyLimitBreachSlotStatus status;

    public LegacyLimitBreachSlot(
            String code,
            String name,
            String summary,
            int createdAt,
            int windowDays,
            String locale,
            String description,
            String label,
            LegacyLimitBreachSlotStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.locale = locale;
        this.description = description;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getDescription() {
        return description;
    }

    public String getLabel() {
        return label;
    }

    public LegacyLimitBreachSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyLimitBreachSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyLimitBreachSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LegacyLimitBreachSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyLimitBreachSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy limit breach slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy limit breach slot", code);
    }

    public double projectedVolume() {
        return Math.round((double) windowDays * (double) createdAt * 100.0) / 100.0;
    }

    public LegacyLimitBreachSlot copy() {
        return new LegacyLimitBreachSlot(
                code,
                name,
                summary,
                createdAt,
                windowDays,
                locale,
                description,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
