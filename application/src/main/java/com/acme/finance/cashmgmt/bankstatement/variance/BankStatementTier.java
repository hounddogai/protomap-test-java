package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;

/** A bank statement tier. Its code is unique within a tenant. */
public final class BankStatementTier {
    private String code;
    private String title;
    private String summary;
    private int startsAt;
    private final boolean pinned;
    private final int valueDate;
    private final double interestRate;
    private final int retries;
    private BankStatementTierStatus status;

    public BankStatementTier(
            String code,
            String title,
            String summary,
            int startsAt,
            boolean pinned,
            int valueDate,
            double interestRate,
            int retries,
            BankStatementTierStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.valueDate = valueDate;
        this.interestRate = interestRate;
        this.retries = retries;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRetries() {
        return retries;
    }

    public BankStatementTierStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementTierStatus status) {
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

    public boolean canMoveTo(BankStatementTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BankStatementTierStatus.REJECTED;
            }
            case REJECTED -> {
                return next == BankStatementTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BankStatementTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) retries + interestRate) * 100.0) / 100.0;
    }

    public BankStatementTier copy() {
        return new BankStatementTier(code, title, summary, startsAt, pinned, valueDate, interestRate, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
