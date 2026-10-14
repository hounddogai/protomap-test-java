package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;

/** One capped filing baseline, with what the planners need to act on it. */
public final class CappedFilingBaseline {
    private String code;
    private String name;
    private final boolean archived;
    private String glAccount;
    private final double principal;
    private int limit;
    private final int quantity;
    private CappedFilingBaselineStatus status;

    public CappedFilingBaseline(
            String code,
            String name,
            boolean archived,
            String glAccount,
            double principal,
            int limit,
            int quantity,
            CappedFilingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.glAccount = glAccount;
        this.principal = principal;
        this.limit = limit;
        this.quantity = quantity;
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

    public boolean isArchived() {
        return archived;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getQuantity() {
        return quantity;
    }

    public CappedFilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CappedFilingBaselineStatus status) {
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

    public boolean canMoveTo(CappedFilingBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CappedFilingBaselineStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == CappedFilingBaselineStatus.COMPLETED;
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

    public void moveTo(CappedFilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((principal + (double) limit) * 100.0) / 100.0;
    }

    public CappedFilingBaseline copy() {
        return new CappedFilingBaseline(code, name, archived, glAccount, principal, limit, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
