package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.text.Text;

/** A bank statement quota as the bank statement team keeps it. */
public final class BankStatementQuota {
    private String code;
    private final String title;
    private final double discount;
    private double budget;
    private final int graceDays;
    private final String counterparty;
    private BankStatementQuotaStatus status;

    public BankStatementQuota(
            String code,
            String title,
            double discount,
            double budget,
            int graceDays,
            String counterparty,
            BankStatementQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.budget = budget;
        this.graceDays = graceDays;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public BankStatementQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BankStatementQuotaStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) graceDays + discount) * 100.0) / 100.0;
    }

    public BankStatementQuota copy() {
        return new BankStatementQuota(code, title, discount, budget, graceDays, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
