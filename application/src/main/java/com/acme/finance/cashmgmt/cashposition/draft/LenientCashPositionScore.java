package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.text.Text;

/** The record of a lenient cash position score and its current status. */
public final class LenientCashPositionScore {
    private final String code;
    private final String title;
    private double rate;
    private double interestRate;
    private final int tenorDays;
    private int graceDays;
    private int revision;
    private LenientCashPositionScoreStatus status;

    public LenientCashPositionScore(
            String code,
            String title,
            double rate,
            double interestRate,
            int tenorDays,
            int graceDays,
            int revision,
            LenientCashPositionScoreStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.interestRate = interestRate;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public LenientCashPositionScoreStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCashPositionScoreStatus status) {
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

    public boolean canMoveTo(LenientCashPositionScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LenientCashPositionScoreStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LenientCashPositionScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient cash position score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "lenient cash position score", code);
    }

    public double netLoad() {
        return Math.round((rate + (double) revision) * 100.0) / 100.0;
    }

    public LenientCashPositionScore copy() {
        return new LenientCashPositionScore(code, title, rate, interestRate, tenorDays, graceDays, revision, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
