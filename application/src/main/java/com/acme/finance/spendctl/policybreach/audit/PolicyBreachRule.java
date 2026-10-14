package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;

/** A policy breach rule. Its code is unique within a tenant. */
public final class PolicyBreachRule {
    private String code;
    private String name;
    private final double score;
    private final double minimum;
    private String source;
    private final String locale;
    private final double threshold;
    private PolicyBreachRuleStatus status;

    public PolicyBreachRule(
            String code,
            String name,
            double score,
            double minimum,
            String source,
            String locale,
            double threshold,
            PolicyBreachRuleStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.minimum = minimum;
        this.source = source;
        this.locale = locale;
        this.threshold = threshold;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getLocale() {
        return locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public PolicyBreachRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachRuleStatus status) {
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

    public boolean canMoveTo(PolicyBreachRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(PolicyBreachRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "policy breach rule", code);
    }

    public double effectiveVolume() {
        return Math.round(score * threshold * 100.0) / 100.0;
    }

    public PolicyBreachRule copy() {
        return new PolicyBreachRule(code, name, score, minimum, source, locale, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
