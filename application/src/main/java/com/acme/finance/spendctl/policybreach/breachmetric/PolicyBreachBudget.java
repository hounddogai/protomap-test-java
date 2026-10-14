package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.text.Text;

/** A policy breach budget as the policy breach team keeps it. */
public final class PolicyBreachBudget {
    private final String code;
    private String name;
    private final String label;
    private final double minimum;
    private int version;
    private PolicyBreachBudgetStatus status;

    public PolicyBreachBudget(
            String code,
            String name,
            String label,
            double minimum,
            int version,
            PolicyBreachBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.minimum = minimum;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public PolicyBreachBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachBudgetStatus status) {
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

    public boolean canMoveTo(PolicyBreachBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PolicyBreachBudgetStatus.EXPIRED;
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

    public void moveTo(PolicyBreachBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((minimum + (double) version) * 100.0) / 100.0;
    }

    public PolicyBreachBudget copy() {
        return new PolicyBreachBudget(code, name, label, minimum, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
