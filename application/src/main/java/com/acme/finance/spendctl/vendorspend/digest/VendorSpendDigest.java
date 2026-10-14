package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.text.Text;

/** A vendor spend digest. Its code is unique within a tenant. */
public final class VendorSpendDigest {
    private final String code;
    private String label;
    private int expiresAt;
    private String counterparty;
    private final boolean visible;
    private final String channel;
    private final int batchSize;
    private VendorSpendDigestStatus status;

    public VendorSpendDigest(
            String code,
            String label,
            int expiresAt,
            String counterparty,
            boolean visible,
            String channel,
            int batchSize,
            VendorSpendDigestStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.visible = visible;
        this.channel = channel;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public VendorSpendDigestStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendDigestStatus status) {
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

    public boolean canMoveTo(VendorSpendDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == VendorSpendDigestStatus.DONE;
            }
            case DONE -> {
                return next == VendorSpendDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend digest", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) batchSize - (double) expiresAt) * 100.0) / 100.0;
    }

    public VendorSpendDigest copy() {
        return new VendorSpendDigest(code, label, expiresAt, counterparty, visible, channel, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
