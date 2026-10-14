package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.text.Text;

/** A exposure request as the exposure team keeps it. */
public final class ExposureRequest {
    private final String code;
    private final String label;
    private final boolean visible;
    private final String counterparty;
    private final String ledgerCode;
    private int createdAt;
    private final boolean approved;
    private final String reviewer;
    private final double ratio;
    private final int graceDays;
    private ExposureRequestStatus status;

    public ExposureRequest(
            String code,
            String label,
            boolean visible,
            String counterparty,
            String ledgerCode,
            int createdAt,
            boolean approved,
            String reviewer,
            double ratio,
            int graceDays,
            ExposureRequestStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
        this.createdAt = createdAt;
        this.approved = approved;
        this.reviewer = reviewer;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRatio() {
        return ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public ExposureRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureRequestStatus status) {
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

    public boolean canMoveTo(ExposureRequestStatus next) {
        switch (status) {
            case NEW -> {
                return next == ExposureRequestStatus.QUEUED;
            }
            case QUEUED -> {
                return next == ExposureRequestStatus.FAILED;
            }
            case RUNNING -> {
                return next == ExposureRequestStatus.DONE || next == ExposureRequestStatus.FAILED;
            }
            case DONE -> {
                return next == ExposureRequestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ExposureRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedVolume() {
        return Math.round(ratio * (double) createdAt * 100.0) / 100.0;
    }

    public ExposureRequest copy() {
        return new ExposureRequest(
                code,
                label,
                visible,
                counterparty,
                ledgerCode,
                createdAt,
                approved,
                reviewer,
                ratio,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
