package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One limit breach policy, with what the planners need to act on it. */
public final class LimitBreachPolicy {
    private final String code;
    private final String label;
    private final double score;
    private final String entityCode;
    private final Map<String, String> attributes;
    private final double exposure;
    private final double threshold;
    private final String phone;
    private LimitBreachPolicyStatus status;

    public LimitBreachPolicy(
            String code,
            String label,
            double score,
            String entityCode,
            Map<String, String> attributes,
            double exposure,
            double threshold,
            String phone,
            LimitBreachPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.entityCode = entityCode;
        this.attributes = attributes;
        this.exposure = exposure;
        this.threshold = threshold;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getExposure() {
        return exposure;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getPhone() {
        return phone;
    }

    public LimitBreachPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LimitBreachPolicyStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double netExposure() {
        return Math.round((score + threshold) * 100.0) / 100.0;
    }

    public LimitBreachPolicy copy() {
        return new LimitBreachPolicy(code, label, score, entityCode, attributes, exposure, threshold, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
