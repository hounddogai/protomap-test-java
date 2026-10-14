package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.text.Text;

/** A strict covenant plan. Its code is unique within a tenant. */
public final class StrictCovenantPlan {
    private final String code;
    private final String name;
    private final String ownerId;
    private final String ledgerCode;
    private final String locale;
    private final double principal;
    private StrictCovenantPlanStatus status;

    public StrictCovenantPlan(
            String code,
            String name,
            String ownerId,
            String ledgerCode,
            String locale,
            double principal,
            StrictCovenantPlanStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.ledgerCode = ledgerCode;
        this.locale = locale;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getLocale() {
        return locale;
    }

    public double getPrincipal() {
        return principal;
    }

    public StrictCovenantPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCovenantPlanStatus status) {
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

    public boolean canMoveTo(StrictCovenantPlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictCovenantPlanStatus.RUNNING || next == StrictCovenantPlanStatus.DONE;
            }
            case QUEUED -> {
                return next == StrictCovenantPlanStatus.RUNNING || next == StrictCovenantPlanStatus.DONE;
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
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictCovenantPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict covenant plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return principal;
    }

    public StrictCovenantPlan copy() {
        return new StrictCovenantPlan(code, name, ownerId, ledgerCode, locale, principal, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
