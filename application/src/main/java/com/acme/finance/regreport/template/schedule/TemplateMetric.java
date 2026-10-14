package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;

/** One template metric, with what the planners need to act on it. */
public final class TemplateMetric {
    private final String code;
    private final String name;
    private final double amount;
    private String description;
    private int endsAt;
    private final String timezone;
    private final double maximum;
    private final String locale;
    private TemplateMetricStatus status;

    public TemplateMetric(
            String code,
            String name,
            double amount,
            String description,
            int endsAt,
            String timezone,
            double maximum,
            String locale,
            TemplateMetricStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.description = description;
        this.endsAt = endsAt;
        this.timezone = timezone;
        this.maximum = maximum;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLocale() {
        return locale;
    }

    public TemplateMetricStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateMetricStatus status) {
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

    public boolean canMoveTo(TemplateMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TemplateMetricStatus.IN_PROGRESS || next == TemplateMetricStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == TemplateMetricStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "template metric", code);
    }

    public double weightedExposure() {
        return Math.round((maximum - (double) endsAt) * 100.0) / 100.0;
    }

    public TemplateMetric copy() {
        return new TemplateMetric(code, name, amount, description, endsAt, timezone, maximum, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
