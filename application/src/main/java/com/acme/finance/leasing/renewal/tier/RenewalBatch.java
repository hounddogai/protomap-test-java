package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;

/** A renewal batch. Its code is unique within a tenant. */
public final class RenewalBatch {
    private String code;
    private String name;
    private int createdAt;
    private int retries;
    private final double taxRate;
    private final double score;
    private String region;
    private final String source;
    private final int sequence;
    private RenewalBatchStatus status;

    public RenewalBatch(
            String code,
            String name,
            int createdAt,
            int retries,
            double taxRate,
            double score,
            String region,
            String source,
            int sequence,
            RenewalBatchStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.retries = retries;
        this.taxRate = taxRate;
        this.score = score;
        this.region = region;
        this.source = source;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSource() {
        return source;
    }

    public int getSequence() {
        return sequence;
    }

    public RenewalBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalBatchStatus status) {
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

    public boolean canMoveTo(RenewalBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(RenewalBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round((double) createdAt * (double) retries * 100.0) / 100.0;
    }

    public RenewalBatch copy() {
        return new RenewalBatch(code, name, createdAt, retries, taxRate, score, region, source, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
