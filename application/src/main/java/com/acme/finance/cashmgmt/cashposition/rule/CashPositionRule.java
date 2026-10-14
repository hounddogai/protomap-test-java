package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;

/** A cash position rule. Its code is unique within a tenant. */
public final class CashPositionRule {
    private final String code;
    private String name;
    private final double fxRate;
    private String externalRef;
    private String label;
    private double principal;
    private final String ownerId;
    private final double minimum;
    private CashPositionRuleStatus status;

    public CashPositionRule(
            String code,
            String name,
            double fxRate,
            String externalRef,
            String label,
            double principal,
            String ownerId,
            double minimum,
            CashPositionRuleStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.externalRef = externalRef;
        this.label = label;
        this.principal = principal;
        this.ownerId = ownerId;
        this.minimum = minimum;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMinimum() {
        return minimum;
    }

    public CashPositionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionRuleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CashPositionRuleStatus.RUNNING || next == CashPositionRuleStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == CashPositionRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((minimum + principal) * 100.0) / 100.0;
    }

    public CashPositionRule copy() {
        return new CashPositionRule(code, name, fxRate, externalRef, label, principal, ownerId, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
