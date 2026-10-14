package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;

/** One plan version window, with what the planners need to act on it. */
public final class PlanVersionWindow {
    private String code;
    private String name;
    private final String unit;
    private String country;
    private final String ownerId;
    private final int quantity;
    private PlanVersionWindowStatus status;

    public PlanVersionWindow(
            String code,
            String name,
            String unit,
            String country,
            String ownerId,
            int quantity,
            PlanVersionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.country = country;
        this.ownerId = ownerId;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public PlanVersionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PlanVersionWindow copy() {
        return new PlanVersionWindow(code, name, unit, country, ownerId, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
