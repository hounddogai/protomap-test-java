package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.text.Text;

/** A collateral batch as the collateral team keeps it. */
public final class CollateralBatch {
    private String code;
    private final String name;
    private final boolean visible;
    private int retries;
    private final int capacity;
    private String reviewer;
    private final String summary;
    private final String region;
    private final String channel;
    private final String glAccount;
    private int version;
    private CollateralBatchStatus status;

    public CollateralBatch(
            String code,
            String name,
            boolean visible,
            int retries,
            int capacity,
            String reviewer,
            String summary,
            String region,
            String channel,
            String glAccount,
            int version,
            CollateralBatchStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.retries = retries;
        this.capacity = capacity;
        this.reviewer = reviewer;
        this.summary = summary;
        this.region = region;
        this.channel = channel;
        this.glAccount = glAccount;
        this.version = version;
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

    public boolean isVisible() {
        return visible;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public String getRegion() {
        return region;
    }

    public String getChannel() {
        return channel;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CollateralBatchStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralBatchStatus status) {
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

    public boolean canMoveTo(CollateralBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CollateralBatchStatus.REVOKED;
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

    public void moveTo(CollateralBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "collateral batch", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) capacity + (double) retries) * 100.0) / 100.0;
    }

    public CollateralBatch copy() {
        return new CollateralBatch(
                code,
                name,
                visible,
                retries,
                capacity,
                reviewer,
                summary,
                region,
                channel,
                glAccount,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
