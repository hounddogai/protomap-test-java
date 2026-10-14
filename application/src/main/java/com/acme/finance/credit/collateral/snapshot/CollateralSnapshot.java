package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a collateral snapshot and its current status. */
public final class CollateralSnapshot {
    private String code;
    private final String label;
    private String locale;
    private final int retries;
    private final String entityCode;
    private final String invoiceRef;
    private double margin;
    private final boolean approved;
    private int startsAt;
    private final int windowDays;
    private CollateralSnapshotStatus status;

    public CollateralSnapshot(
            String code,
            String label,
            String locale,
            int retries,
            String entityCode,
            String invoiceRef,
            double margin,
            boolean approved,
            int startsAt,
            int windowDays,
            CollateralSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.retries = retries;
        this.entityCode = entityCode;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.approved = approved;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getRetries() {
        return retries;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public CollateralSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CollateralSnapshotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CollateralSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round(((double) windowDays - (double) startsAt) * 100.0) / 100.0;
    }

    public CollateralSnapshot copy() {
        return new CollateralSnapshot(
                code,
                label,
                locale,
                retries,
                entityCode,
                invoiceRef,
                margin,
                approved,
                startsAt,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
