package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;

/** The record of a primary accrual assignment and its current status. */
public final class PrimaryAccrualAssignment {
    private String code;
    private final String title;
    private final boolean visible;
    private final String entityCode;
    private final int batchSize;
    private PrimaryAccrualAssignmentStatus status;

    public PrimaryAccrualAssignment(
            String code,
            String title,
            boolean visible,
            String entityCode,
            int batchSize,
            PrimaryAccrualAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.entityCode = entityCode;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PrimaryAccrualAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAccrualAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryAccrualAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAccrualAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary accrual assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public PrimaryAccrualAssignment copy() {
        return new PrimaryAccrualAssignment(code, title, visible, entityCode, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
