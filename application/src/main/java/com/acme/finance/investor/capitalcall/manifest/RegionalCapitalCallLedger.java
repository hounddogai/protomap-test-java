package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;

/** A regional capital call ledger as the capital call team keeps it. */
public final class RegionalCapitalCallLedger {
    private String code;
    private String title;
    private String reviewer;
    private final String glAccount;
    private final String fiscalPeriod;
    private double amount;
    private RegionalCapitalCallLedgerStatus status;

    public RegionalCapitalCallLedger(
            String code,
            String title,
            String reviewer,
            String glAccount,
            String fiscalPeriod,
            double amount,
            RegionalCapitalCallLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.glAccount = glAccount;
        this.fiscalPeriod = fiscalPeriod;
        this.amount = amount;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public RegionalCapitalCallLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCapitalCallLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCapitalCallLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RegionalCapitalCallLedgerStatus.STOPPED;
            }
            case READY -> {
                return next == RegionalCapitalCallLedgerStatus.DRAINING || next == RegionalCapitalCallLedgerStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalCapitalCallLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional capital call ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return amount;
    }

    public RegionalCapitalCallLedger copy() {
        return new RegionalCapitalCallLedger(code, title, reviewer, glAccount, fiscalPeriod, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
