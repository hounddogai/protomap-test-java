package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a pending scenario reservation and its current status. */
public final class PendingScenarioReservation {
    private final String code;
    private final String label;
    private int endsAt;
    private final double score;
    private final int quantity;
    private PendingScenarioReservationStatus status;

    public PendingScenarioReservation(
            String code,
            String label,
            int endsAt,
            double score,
            int quantity,
            PendingScenarioReservationStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.score = score;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getScore() {
        return score;
    }

    public int getQuantity() {
        return quantity;
    }

    public PendingScenarioReservationStatus getStatus() {
        return status;
    }

    public void setStatus(PendingScenarioReservationStatus status) {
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

    public boolean canMoveTo(PendingScenarioReservationStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingScenarioReservationStatus.FAILED;
            }
            case QUEUED -> {
                return next == PendingScenarioReservationStatus.DONE;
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

    public void moveTo(PendingScenarioReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending scenario reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) quantity - (double) endsAt) * 100.0) / 100.0;
    }

    public PendingScenarioReservation copy() {
        return new PendingScenarioReservation(code, label, endsAt, score, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
