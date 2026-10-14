package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.text.Text;

/** One adaptive reconciliation reservation, with what the planners need to act on it. */
public final class AdaptiveReconciliationReservation {
    private final String code;
    private String title;
    private int version;
    private final boolean active;
    private final double weight;
    private final int batchSize;
    private final String locale;
    private double taxRate;
    private final boolean approved;
    private AdaptiveReconciliationReservationStatus status;

    public AdaptiveReconciliationReservation(
            String code,
            String title,
            int version,
            boolean active,
            double weight,
            int batchSize,
            String locale,
            double taxRate,
            boolean approved,
            AdaptiveReconciliationReservationStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.active = active;
        this.weight = weight;
        this.batchSize = batchSize;
        this.locale = locale;
        this.taxRate = taxRate;
        this.approved = approved;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLocale() {
        return locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public AdaptiveReconciliationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveReconciliationReservationStatus status) {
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

    public boolean canMoveTo(AdaptiveReconciliationReservationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AdaptiveReconciliationReservationStatus.DONE;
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

    public void moveTo(AdaptiveReconciliationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive reconciliation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "adaptive reconciliation reservation", code);
    }

    public double effectiveValue() {
        return Math.round((double) batchSize * weight * 100.0) / 100.0;
    }

    public AdaptiveReconciliationReservation copy() {
        return new AdaptiveReconciliationReservation(
                code,
                title,
                version,
                active,
                weight,
                batchSize,
                locale,
                taxRate,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
