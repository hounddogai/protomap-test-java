package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;

/** A manual plan version reservation as the plan version team keeps it. */
public final class ManualPlanVersionReservation {
    private final String code;
    private String title;
    private double maximum;
    private final int retries;
    private String externalRef;
    private int createdAt;
    private String reviewer;
    private final String segment;
    private double margin;
    private ManualPlanVersionReservationStatus status;

    public ManualPlanVersionReservation(
            String code,
            String title,
            double maximum,
            int retries,
            String externalRef,
            int createdAt,
            String reviewer,
            String segment,
            double margin,
            ManualPlanVersionReservationStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.retries = retries;
        this.externalRef = externalRef;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.segment = segment;
        this.margin = margin;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getRetries() {
        return retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ManualPlanVersionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPlanVersionReservationStatus status) {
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

    public boolean canMoveTo(ManualPlanVersionReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualPlanVersionReservationStatus.READY || next == ManualPlanVersionReservationStatus.DRAINING;
            }
            case WARMING -> {
                return next == ManualPlanVersionReservationStatus.READY;
            }
            case READY -> {
                return next == ManualPlanVersionReservationStatus.DRAINING;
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

    public void moveTo(ManualPlanVersionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual plan version reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round((double) retries * margin * 100.0) / 100.0;
    }

    public ManualPlanVersionReservation copy() {
        return new ManualPlanVersionReservation(
                code,
                title,
                maximum,
                retries,
                externalRef,
                createdAt,
                reviewer,
                segment,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
