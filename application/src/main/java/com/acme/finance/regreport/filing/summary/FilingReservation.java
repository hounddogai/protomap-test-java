package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.text.Text;

/** The record of a filing reservation and its current status. */
public final class FilingReservation {
    private final String code;
    private String title;
    private final int batchSize;
    private final String costCenter;
    private final boolean active;
    private final double fxRate;
    private final String entityCode;
    private int tenorDays;
    private final String description;
    private FilingReservationStatus status;

    public FilingReservation(
            String code,
            String title,
            int batchSize,
            String costCenter,
            boolean active,
            double fxRate,
            String entityCode,
            int tenorDays,
            String description,
            FilingReservationStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.active = active;
        this.fxRate = fxRate;
        this.entityCode = entityCode;
        this.tenorDays = tenorDays;
        this.description = description;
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

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isActive() {
        return active;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getDescription() {
        return description;
    }

    public FilingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(FilingReservationStatus status) {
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

    public boolean canMoveTo(FilingReservationStatus next) {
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
                return next == FilingReservationStatus.REJECTED || next == FilingReservationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FilingReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round(((double) tenorDays + fxRate) * 100.0) / 100.0;
    }

    public FilingReservation copy() {
        return new FilingReservation(
                code,
                title,
                batchSize,
                costCenter,
                active,
                fxRate,
                entityCode,
                tenorDays,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
