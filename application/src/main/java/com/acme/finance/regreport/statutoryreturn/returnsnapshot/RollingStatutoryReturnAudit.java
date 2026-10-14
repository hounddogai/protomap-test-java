package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.text.Text;

/** A rolling statutory return audit. Its code is unique within a tenant. */
public final class RollingStatutoryReturnAudit {
    private final String code;
    private final String title;
    private final double exposure;
    private final int batchSize;
    private final double margin;
    private int updatedAt;
    private final int sequence;
    private final String category;
    private RollingStatutoryReturnAuditStatus status;

    public RollingStatutoryReturnAudit(
            String code,
            String title,
            double exposure,
            int batchSize,
            double margin,
            int updatedAt,
            int sequence,
            String category,
            RollingStatutoryReturnAuditStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.batchSize = batchSize;
        this.margin = margin;
        this.updatedAt = updatedAt;
        this.sequence = sequence;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCategory() {
        return category;
    }

    public RollingStatutoryReturnAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStatutoryReturnAuditStatus status) {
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

    public boolean canMoveTo(RollingStatutoryReturnAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingStatutoryReturnAuditStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == RollingStatutoryReturnAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingStatutoryReturnAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling statutory return audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round((double) updatedAt * (double) sequence * 100.0) / 100.0;
    }

    public RollingStatutoryReturnAudit copy() {
        return new RollingStatutoryReturnAudit(
                code,
                title,
                exposure,
                batchSize,
                margin,
                updatedAt,
                sequence,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
