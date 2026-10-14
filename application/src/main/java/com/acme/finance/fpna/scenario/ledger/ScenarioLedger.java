package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.text.Text;

/** A scenario ledger as the scenario team keeps it. */
public final class ScenarioLedger {
    private final String code;
    private String title;
    private String costCenter;
    private final String unit;
    private final String ledgerCode;
    private int bookingDate;
    private final double margin;
    private final boolean visible;
    private final int tenorDays;
    private final boolean active;
    private final int limit;
    private ScenarioLedgerStatus status;

    public ScenarioLedger(
            String code,
            String title,
            String costCenter,
            String unit,
            String ledgerCode,
            int bookingDate,
            double margin,
            boolean visible,
            int tenorDays,
            boolean active,
            int limit,
            ScenarioLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.unit = unit;
        this.ledgerCode = ledgerCode;
        this.bookingDate = bookingDate;
        this.margin = margin;
        this.visible = visible;
        this.tenorDays = tenorDays;
        this.active = active;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getUnit() {
        return unit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isActive() {
        return active;
    }

    public int getLimit() {
        return limit;
    }

    public ScenarioLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioLedgerStatus status) {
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

    public boolean canMoveTo(ScenarioLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScenarioLedgerStatus.WARMING;
            }
            case WARMING -> {
                return next == ScenarioLedgerStatus.DRAINING || next == ScenarioLedgerStatus.STOPPED;
            }
            case READY -> {
                return next == ScenarioLedgerStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScenarioLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario ledger", code);
    }

    public double netLoad() {
        return Math.round((double) tenorDays * (double) limit * 100.0) / 100.0;
    }

    public ScenarioLedger copy() {
        return new ScenarioLedger(
                code,
                title,
                costCenter,
                unit,
                ledgerCode,
                bookingDate,
                margin,
                visible,
                tenorDays,
                active,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
