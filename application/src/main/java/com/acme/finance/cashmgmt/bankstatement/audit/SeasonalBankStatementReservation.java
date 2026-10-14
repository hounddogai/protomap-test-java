package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;

/** One seasonal bank statement reservation, with what the planners need to act on it. */
public final class SeasonalBankStatementReservation {
    private String code;
    private String title;
    private final double approvalLimit;
    private final String externalRef;
    private final String source;
    private int createdAt;
    private final double floorValue;
    private final String summary;
    private SeasonalBankStatementReservationStatus status;

    public SeasonalBankStatementReservation(
            String code,
            String title,
            double approvalLimit,
            String externalRef,
            String source,
            int createdAt,
            double floorValue,
            String summary,
            SeasonalBankStatementReservationStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.source = source;
        this.createdAt = createdAt;
        this.floorValue = floorValue;
        this.summary = summary;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSummary() {
        return summary;
    }

    public SeasonalBankStatementReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalBankStatementReservationStatus status) {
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

    public boolean canMoveTo(SeasonalBankStatementReservationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalBankStatementReservationStatus.DRAINING || next == SeasonalBankStatementReservationStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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

    public void moveTo(SeasonalBankStatementReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal bank statement reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) createdAt * floorValue * 100.0) / 100.0;
    }

    public SeasonalBankStatementReservation copy() {
        return new SeasonalBankStatementReservation(
                code,
                title,
                approvalLimit,
                externalRef,
                source,
                createdAt,
                floorValue,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
