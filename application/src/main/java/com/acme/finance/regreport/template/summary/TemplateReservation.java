package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;

/** One template reservation, with what the planners need to act on it. */
public final class TemplateReservation {
    private final String code;
    private final String title;
    private final double weight;
    private final int sequence;
    private final String costCenter;
    private final String reviewer;
    private final double cost;
    private final double amount;
    private TemplateReservationStatus status;

    public TemplateReservation(
            String code,
            String title,
            double weight,
            int sequence,
            String costCenter,
            String reviewer,
            double cost,
            double amount,
            TemplateReservationStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.reviewer = reviewer;
        this.cost = cost;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public double getAmount() {
        return amount;
    }

    public TemplateReservationStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TemplateReservationStatus.GRANTED;
            }
            case GRANTED -> {
                return next == TemplateReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) sequence + cost) * 100.0) / 100.0;
    }

    public TemplateReservation copy() {
        return new TemplateReservation(code, title, weight, sequence, costCenter, reviewer, cost, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
