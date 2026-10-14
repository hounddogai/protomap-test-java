package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.text.Text;

/** A tax lot reservation as the tax lot team keeps it. */
public final class TaxLotReservation {
    private final String code;
    private final String title;
    private final String externalRef;
    private final double margin;
    private int startsAt;
    private final int tenorDays;
    private final double ratio;
    private TaxLotReservationStatus status;

    public TaxLotReservation(
            String code,
            String title,
            String externalRef,
            double margin,
            int startsAt,
            int tenorDays,
            double ratio,
            TaxLotReservationStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.margin = margin;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMargin() {
        return margin;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRatio() {
        return ratio;
    }

    public TaxLotReservationStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotReservationStatus status) {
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

    public boolean canMoveTo(TaxLotReservationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == TaxLotReservationStatus.DRAINING || next == TaxLotReservationStatus.STOPPED;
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

    public void moveTo(TaxLotReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot reservation", code);
    }

    public double effectiveValue() {
        return Math.round((double) tenorDays * (double) startsAt * 100.0) / 100.0;
    }

    public TaxLotReservation copy() {
        return new TaxLotReservation(code, title, externalRef, margin, startsAt, tenorDays, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
