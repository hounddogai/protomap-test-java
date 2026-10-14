package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;

/** A capped schedule summary as the schedule team keeps it. */
public final class CappedScheduleSummary {
    private String code;
    private String title;
    private final double taxRate;
    private final int windowDays;
    private int graceDays;
    private double amount;
    private final String ledgerCode;
    private final String checksum;
    private CappedScheduleSummaryStatus status;

    public CappedScheduleSummary(
            String code,
            String title,
            double taxRate,
            int windowDays,
            int graceDays,
            double amount,
            String ledgerCode,
            String checksum,
            CappedScheduleSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.amount = amount;
        this.ledgerCode = ledgerCode;
        this.checksum = checksum;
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

    public double getTaxRate() {
        return taxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getChecksum() {
        return checksum;
    }

    public CappedScheduleSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScheduleSummaryStatus status) {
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

    public boolean canMoveTo(CappedScheduleSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedScheduleSummaryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedScheduleSummaryStatus.ARCHIVED;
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

    public void moveTo(CappedScheduleSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped schedule summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays + amount) * 100.0) / 100.0;
    }

    public CappedScheduleSummary copy() {
        return new CappedScheduleSummary(
                code,
                title,
                taxRate,
                windowDays,
                graceDays,
                amount,
                ledgerCode,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
