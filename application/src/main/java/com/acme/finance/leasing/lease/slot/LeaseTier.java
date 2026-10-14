package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A lease tier as the lease team keeps it. */
public final class LeaseTier {
    private final String code;
    private String label;
    private int expiresAt;
    private double interestRate;
    private final double weight;
    private final String region;
    private int createdAt;
    private final List<String> tags;
    private final double maximum;
    private final String entityCode;
    private final String glAccount;
    private LeaseTierStatus status;

    public LeaseTier(
            String code,
            String label,
            int expiresAt,
            double interestRate,
            double weight,
            String region,
            int createdAt,
            List<String> tags,
            double maximum,
            String entityCode,
            String glAccount,
            LeaseTierStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
        this.weight = weight;
        this.region = region;
        this.createdAt = createdAt;
        this.tags = tags;
        this.maximum = maximum;
        this.entityCode = entityCode;
        this.glAccount = glAccount;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getWeight() {
        return weight;
    }

    public String getRegion() {
        return region;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public LeaseTierStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseTierStatus status) {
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

    public boolean canMoveTo(LeaseTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == LeaseTierStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedTotal() {
        return Math.round((maximum - (double) expiresAt) * 100.0) / 100.0;
    }

    public LeaseTier copy() {
        return new LeaseTier(
                code,
                label,
                expiresAt,
                interestRate,
                weight,
                region,
                createdAt,
                tags,
                maximum,
                entityCode,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
