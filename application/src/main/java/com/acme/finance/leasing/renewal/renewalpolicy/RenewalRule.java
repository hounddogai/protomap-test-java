package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;

/** One renewal rule, with what the planners need to act on it. */
public final class RenewalRule {
    private String code;
    private String name;
    private String label;
    private String currency;
    private final double score;
    private final String locale;
    private final String costCenter;
    private RenewalRuleStatus status;

    public RenewalRule(
            String code,
            String name,
            String label,
            String currency,
            double score,
            String locale,
            String costCenter,
            RenewalRuleStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.currency = currency;
        this.score = score;
        this.locale = locale;
        this.costCenter = costCenter;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getScore() {
        return score;
    }

    public String getLocale() {
        return locale;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public RenewalRuleStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RenewalRuleStatus.REJECTED || next == RenewalRuleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public RenewalRule copy() {
        return new RenewalRule(code, name, label, currency, score, locale, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
