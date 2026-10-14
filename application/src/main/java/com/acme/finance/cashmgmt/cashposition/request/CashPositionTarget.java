package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;

/** One cash position target, with what the planners need to act on it. */
public final class CashPositionTarget {
    private String code;
    private final String name;
    private String unit;
    private int revision;
    private final int batchSize;
    private String entityCode;
    private final double margin;
    private final String source;
    private final String category;
    private int updatedAt;
    private CashPositionTargetStatus status;

    public CashPositionTarget(
            String code,
            String name,
            String unit,
            int revision,
            int batchSize,
            String entityCode,
            double margin,
            String source,
            String category,
            int updatedAt,
            CashPositionTargetStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.revision = revision;
        this.batchSize = batchSize;
        this.entityCode = entityCode;
        this.margin = margin;
        this.source = source;
        this.category = category;
        this.updatedAt = updatedAt;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public String getCategory() {
        return category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CashPositionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionTargetStatus status) {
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

    public boolean canMoveTo(CashPositionTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == CashPositionTargetStatus.QUEUED || next == CashPositionTargetStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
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
                return next == CashPositionTargetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "cash position target", code);
    }

    public double adjustedTotal() {
        return Math.round(margin * (double) revision * 100.0) / 100.0;
    }

    public CashPositionTarget copy() {
        return new CashPositionTarget(
                code,
                name,
                unit,
                revision,
                batchSize,
                entityCode,
                margin,
                source,
                category,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
