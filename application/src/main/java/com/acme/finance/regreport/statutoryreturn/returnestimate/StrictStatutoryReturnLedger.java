package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;

/** A strict statutory return ledger as the statutory return team keeps it. */
public final class StrictStatutoryReturnLedger {
    private String code;
    private String title;
    private String costCenter;
    private final String checksum;
    private final boolean pinned;
    private final double threshold;
    private int batchSize;
    private StrictStatutoryReturnLedgerStatus status;

    public StrictStatutoryReturnLedger(
            String code,
            String title,
            String costCenter,
            String checksum,
            boolean pinned,
            double threshold,
            int batchSize,
            StrictStatutoryReturnLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.checksum = checksum;
        this.pinned = pinned;
        this.threshold = threshold;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public StrictStatutoryReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StrictStatutoryReturnLedgerStatus status) {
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

    public boolean canMoveTo(StrictStatutoryReturnLedgerStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictStatutoryReturnLedgerStatus.DONE || next == StrictStatutoryReturnLedgerStatus.FAILED;
            }
            case QUEUED -> {
                return next == StrictStatutoryReturnLedgerStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StrictStatutoryReturnLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictStatutoryReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict statutory return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round((threshold + (double) batchSize) * 100.0) / 100.0;
    }

    public StrictStatutoryReturnLedger copy() {
        return new StrictStatutoryReturnLedger(code, title, costCenter, checksum, pinned, threshold, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
