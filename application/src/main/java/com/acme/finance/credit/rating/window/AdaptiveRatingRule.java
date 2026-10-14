package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;

/** A adaptive rating rule. Its code is unique within a tenant. */
public final class AdaptiveRatingRule {
    private final String code;
    private String label;
    private final int tenorDays;
    private final int durationMinutes;
    private String entityCode;
    private final String segment;
    private int createdAt;
    private final String summary;
    private final String timezone;
    private AdaptiveRatingRuleStatus status;

    public AdaptiveRatingRule(
            String code,
            String label,
            int tenorDays,
            int durationMinutes,
            String entityCode,
            String segment,
            int createdAt,
            String summary,
            String timezone,
            AdaptiveRatingRuleStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
        this.entityCode = entityCode;
        this.segment = segment;
        this.createdAt = createdAt;
        this.summary = summary;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getTimezone() {
        return timezone;
    }

    public AdaptiveRatingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveRatingRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AdaptiveRatingRuleStatus.REVOKED || next == AdaptiveRatingRuleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AdaptiveRatingRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRatingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive rating rule", code);
    }

    public double projectedLoad() {
        return Math.round((double) tenorDays * (double) createdAt * 100.0) / 100.0;
    }

    public AdaptiveRatingRule copy() {
        return new AdaptiveRatingRule(
                code,
                label,
                tenorDays,
                durationMinutes,
                entityCode,
                segment,
                createdAt,
                summary,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
