package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;

/** A tiered tax lot reservation. Its code is unique within a tenant. */
public final class TieredTaxLotReservation {
    private String code;
    private String title;
    private double taxRate;
    private final int capacity;
    private double score;
    private final int windowDays;
    private final double rate;
    private TieredTaxLotReservationStatus status;

    public TieredTaxLotReservation(
            String code,
            String title,
            double taxRate,
            int capacity,
            double score,
            int windowDays,
            double rate,
            TieredTaxLotReservationStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.capacity = capacity;
        this.score = score;
        this.windowDays = windowDays;
        this.rate = rate;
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

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRate() {
        return rate;
    }

    public TieredTaxLotReservationStatus getStatus() {
        return status;
    }

    public void setStatus(TieredTaxLotReservationStatus status) {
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

    public boolean canMoveTo(TieredTaxLotReservationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == TieredTaxLotReservationStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == TieredTaxLotReservationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TieredTaxLotReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered tax lot reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered tax lot reservation", code);
    }

    public double projectedValue() {
        return Math.round(score * rate * 100.0) / 100.0;
    }

    public TieredTaxLotReservation copy() {
        return new TieredTaxLotReservation(code, title, taxRate, capacity, score, windowDays, rate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
