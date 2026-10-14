package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;

/** One fallback plan version policy, with what the planners need to act on it. */
public final class FallbackPlanVersionPolicy {
    private String code;
    private String label;
    private final String source;
    private String segment;
    private int windowDays;
    private final int priority;
    private final double taxRate;
    private final String region;
    private final String locale;
    private final String entityCode;
    private FallbackPlanVersionPolicyStatus status;

    public FallbackPlanVersionPolicy(
            String code,
            String label,
            String source,
            String segment,
            int windowDays,
            int priority,
            double taxRate,
            String region,
            String locale,
            String entityCode,
            FallbackPlanVersionPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.segment = segment;
        this.windowDays = windowDays;
        this.priority = priority;
        this.taxRate = taxRate;
        this.region = region;
        this.locale = locale;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSource() {
        return source;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getPriority() {
        return priority;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public FallbackPlanVersionPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPlanVersionPolicyStatus status) {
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

    public boolean canMoveTo(FallbackPlanVersionPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackPlanVersionPolicyStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackPlanVersionPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback plan version policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(taxRate * (double) windowDays * 100.0) / 100.0;
    }

    public FallbackPlanVersionPolicy copy() {
        return new FallbackPlanVersionPolicy(
                code,
                label,
                source,
                segment,
                windowDays,
                priority,
                taxRate,
                region,
                locale,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
