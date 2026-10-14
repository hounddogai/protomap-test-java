package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;

/** A manual standalone price tier as the standalone price team keeps it. */
public final class ManualStandalonePriceTier {
    private final String code;
    private final String title;
    private final double taxRate;
    private final String ownerId;
    private final int sequence;
    private ManualStandalonePriceTierStatus status;

    public ManualStandalonePriceTier(
            String code,
            String title,
            double taxRate,
            String ownerId,
            int sequence,
            ManualStandalonePriceTierStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.ownerId = ownerId;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public ManualStandalonePriceTierStatus getStatus() {
        return status;
    }

    public void setStatus(ManualStandalonePriceTierStatus status) {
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

    public boolean canMoveTo(ManualStandalonePriceTierStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ManualStandalonePriceTierStatus.READY;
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

    public void moveTo(ManualStandalonePriceTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual standalone price tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((taxRate - (double) sequence) * 100.0) / 100.0;
    }

    public ManualStandalonePriceTier copy() {
        return new ManualStandalonePriceTier(code, title, taxRate, ownerId, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
