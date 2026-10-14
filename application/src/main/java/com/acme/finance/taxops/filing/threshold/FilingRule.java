package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;

/** One filing rule, with what the planners need to act on it. */
public final class FilingRule {
    private String code;
    private String label;
    private double exposure;
    private final double cost;
    private String counterparty;
    private FilingRuleStatus status;

    public FilingRule(
            String code,
            String label,
            double exposure,
            double cost,
            String counterparty,
            FilingRuleStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.cost = cost;
        this.counterparty = counterparty;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public FilingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRuleStatus status) {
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

    public boolean canMoveTo(FilingRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FilingRuleStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FilingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round((cost + exposure) * 100.0) / 100.0;
    }

    public FilingRule copy() {
        return new FilingRule(code, label, exposure, cost, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
