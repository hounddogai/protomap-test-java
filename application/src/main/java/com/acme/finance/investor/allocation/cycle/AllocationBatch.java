package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a allocation batch and its current status. */
public final class AllocationBatch {
    private String code;
    private String name;
    private final double ceiling;
    private String country;
    private int sequence;
    private AllocationBatchStatus status;

    public AllocationBatch(
            String code,
            String name,
            double ceiling,
            String country,
            int sequence,
            AllocationBatchStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.country = country;
        this.sequence = sequence;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public AllocationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationBatchStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation batch", code);
    }

    public double effectiveVolume() {
        return Math.round((ceiling + (double) sequence) * 100.0) / 100.0;
    }

    public AllocationBatch copy() {
        return new AllocationBatch(code, name, ceiling, country, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
