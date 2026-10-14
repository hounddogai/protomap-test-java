package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;

/** The record of a covenant forecast and its current status. */
public final class CovenantForecast {
    private String code;
    private final String title;
    private final String description;
    private int startsAt;
    private final String externalRef;
    private final int tenorDays;
    private int sequence;
    private final boolean approved;
    private double floorValue;
    private final boolean archived;
    private final double principal;
    private CovenantForecastStatus status;

    public CovenantForecast(
            String code,
            String title,
            String description,
            int startsAt,
            String externalRef,
            int tenorDays,
            int sequence,
            boolean approved,
            double floorValue,
            boolean archived,
            double principal,
            CovenantForecastStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.startsAt = startsAt;
        this.externalRef = externalRef;
        this.tenorDays = tenorDays;
        this.sequence = sequence;
        this.approved = approved;
        this.floorValue = floorValue;
        this.archived = archived;
        this.principal = principal;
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

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getPrincipal() {
        return principal;
    }

    public CovenantForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantForecastStatus status) {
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

    public boolean canMoveTo(CovenantForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CovenantForecastStatus.APPROVED || next == CovenantForecastStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round((floorValue + (double) sequence) * 100.0) / 100.0;
    }

    public CovenantForecast copy() {
        return new CovenantForecast(
                code,
                title,
                description,
                startsAt,
                externalRef,
                tenorDays,
                sequence,
                approved,
                floorValue,
                archived,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
