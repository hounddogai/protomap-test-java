package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal statutory return request and its current status. */
public final class SeasonalStatutoryReturnRequest {
    private final String code;
    private String title;
    private double floorValue;
    private int tenorDays;
    private final String entityCode;
    private final boolean active;
    private SeasonalStatutoryReturnRequestStatus status;

    public SeasonalStatutoryReturnRequest(
            String code,
            String title,
            double floorValue,
            int tenorDays,
            String entityCode,
            boolean active,
            SeasonalStatutoryReturnRequestStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.active = active;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isActive() {
        return active;
    }

    public SeasonalStatutoryReturnRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalStatutoryReturnRequestStatus status) {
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

    public boolean canMoveTo(SeasonalStatutoryReturnRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalStatutoryReturnRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal statutory return request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) tenorDays - floorValue) * 100.0) / 100.0;
    }

    public SeasonalStatutoryReturnRequest copy() {
        return new SeasonalStatutoryReturnRequest(code, title, floorValue, tenorDays, entityCode, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
