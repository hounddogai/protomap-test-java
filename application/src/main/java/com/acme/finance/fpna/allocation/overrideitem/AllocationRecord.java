package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a allocation record and its current status. */
public final class AllocationRecord {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private final String ledgerCode;
    private final double margin;
    private final String segment;
    private AllocationRecordStatus status;

    public AllocationRecord(
            String code,
            String title,
            String fiscalPeriod,
            String ledgerCode,
            double margin,
            String segment,
            AllocationRecordStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public String getSegment() {
        return segment;
    }

    public AllocationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRecordStatus status) {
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

    public boolean canMoveTo(AllocationRecordStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationRecordStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AllocationRecordStatus.STOPPED;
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

    public void moveTo(AllocationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return margin;
    }

    public AllocationRecord copy() {
        return new AllocationRecord(code, title, fiscalPeriod, ledgerCode, margin, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
