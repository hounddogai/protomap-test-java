package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;

/** A remeasurement request as the remeasurement team keeps it. */
public final class RemeasurementRequest {
    private final String code;
    private final String label;
    private final String entityCode;
    private final String counterparty;
    private final int priority;
    private final String name;
    private final String glAccount;
    private final int tenorDays;
    private final int quantity;
    private final int attempts;
    private final boolean visible;
    private RemeasurementRequestStatus status;

    public RemeasurementRequest(
            String code,
            String label,
            String entityCode,
            String counterparty,
            int priority,
            String name,
            String glAccount,
            int tenorDays,
            int quantity,
            int attempts,
            boolean visible,
            RemeasurementRequestStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.priority = priority;
        this.name = name;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.quantity = quantity;
        this.attempts = attempts;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public RemeasurementRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RemeasurementRequestStatus.VALIDATED || next == RemeasurementRequestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RemeasurementRequestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round(((double) attempts + (double) quantity) * 100.0) / 100.0;
    }

    public RemeasurementRequest copy() {
        return new RemeasurementRequest(
                code,
                label,
                entityCode,
                counterparty,
                priority,
                name,
                glAccount,
                tenorDays,
                quantity,
                attempts,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
