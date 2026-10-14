package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.text.Text;

/** A fund target. Its code is unique within a tenant. */
public final class FundTarget {
    private final String code;
    private final String label;
    private int revision;
    private final double margin;
    private final double taxRate;
    private final String phone;
    private final boolean active;
    private int updatedAt;
    private final String segment;
    private final int batchSize;
    private final String description;
    private FundTargetStatus status;

    public FundTarget(
            String code,
            String label,
            int revision,
            double margin,
            double taxRate,
            String phone,
            boolean active,
            int updatedAt,
            String segment,
            int batchSize,
            String description,
            FundTargetStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.margin = margin;
        this.taxRate = taxRate;
        this.phone = phone;
        this.active = active;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.batchSize = batchSize;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMargin() {
        return margin;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getDescription() {
        return description;
    }

    public FundTargetStatus getStatus() {
        return status;
    }

    public void setStatus(FundTargetStatus status) {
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

    public boolean canMoveTo(FundTargetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FundTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "fund target", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) batchSize + margin) * 100.0) / 100.0;
    }

    public FundTarget copy() {
        return new FundTarget(
                code,
                label,
                revision,
                margin,
                taxRate,
                phone,
                active,
                updatedAt,
                segment,
                batchSize,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
