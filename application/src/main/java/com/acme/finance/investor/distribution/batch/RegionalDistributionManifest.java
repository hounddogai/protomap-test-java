package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;

/** A regional distribution manifest as the distribution team keeps it. */
public final class RegionalDistributionManifest {
    private final String code;
    private String title;
    private int revision;
    private final int batchSize;
    private final int sequence;
    private final String name;
    private int updatedAt;
    private final boolean visible;
    private String category;
    private final double interestRate;
    private RegionalDistributionManifestStatus status;

    public RegionalDistributionManifest(
            String code,
            String title,
            int revision,
            int batchSize,
            int sequence,
            String name,
            int updatedAt,
            boolean visible,
            String category,
            double interestRate,
            RegionalDistributionManifestStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.batchSize = batchSize;
        this.sequence = sequence;
        this.name = name;
        this.updatedAt = updatedAt;
        this.visible = visible;
        this.category = category;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getSequence() {
        return sequence;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public RegionalDistributionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalDistributionManifestStatus status) {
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

    public boolean canMoveTo(RegionalDistributionManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RegionalDistributionManifestStatus.DRAINING || next == RegionalDistributionManifestStatus.STOPPED;
            }
            case WARMING -> {
                return next == RegionalDistributionManifestStatus.STOPPED;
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

    public void moveTo(RegionalDistributionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional distribution manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) sequence - (double) updatedAt) * 100.0) / 100.0;
    }

    public RegionalDistributionManifest copy() {
        return new RegionalDistributionManifest(
                code,
                title,
                revision,
                batchSize,
                sequence,
                name,
                updatedAt,
                visible,
                category,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
