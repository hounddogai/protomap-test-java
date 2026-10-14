package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.text.Text;

/** One default allocation policy, with what the planners need to act on it. */
public final class DefaultAllocationPolicy {
    private final String code;
    private final String title;
    private final String checksum;
    private int version;
    private final double rate;
    private final String invoiceRef;
    private final String reviewer;
    private final double floorValue;
    private DefaultAllocationPolicyStatus status;

    public DefaultAllocationPolicy(
            String code,
            String title,
            String checksum,
            int version,
            double rate,
            String invoiceRef,
            String reviewer,
            double floorValue,
            DefaultAllocationPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.version = version;
        this.rate = rate;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRate() {
        return rate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DefaultAllocationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAllocationPolicyStatus status) {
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

    public boolean canMoveTo(DefaultAllocationPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultAllocationPolicyStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == DefaultAllocationPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultAllocationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default allocation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((floorValue + rate) * 100.0) / 100.0;
    }

    public DefaultAllocationPolicy copy() {
        return new DefaultAllocationPolicy(
                code,
                title,
                checksum,
                version,
                rate,
                invoiceRef,
                reviewer,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
