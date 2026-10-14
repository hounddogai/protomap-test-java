package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.text.Text;

/** A pending driver manifest as the driver team keeps it. */
public final class PendingDriverManifest {
    private final String code;
    private final String name;
    private int createdAt;
    private final String ownerId;
    private final String source;
    private final String glAccount;
    private final String segment;
    private final double threshold;
    private final double minimum;
    private final String description;
    private final int graceDays;
    private PendingDriverManifestStatus status;

    public PendingDriverManifest(
            String code,
            String name,
            int createdAt,
            String ownerId,
            String source,
            String glAccount,
            String segment,
            double threshold,
            double minimum,
            String description,
            int graceDays,
            PendingDriverManifestStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.ownerId = ownerId;
        this.source = source;
        this.glAccount = glAccount;
        this.segment = segment;
        this.threshold = threshold;
        this.minimum = minimum;
        this.description = description;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PendingDriverManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDriverManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingDriverManifestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingDriverManifestStatus.VALIDATED || next == PendingDriverManifestStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PendingDriverManifestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingDriverManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending driver manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending driver manifest", code);
    }

    public double adjustedTotal() {
        return Math.round(minimum * threshold * 100.0) / 100.0;
    }

    public PendingDriverManifest copy() {
        return new PendingDriverManifest(
                code,
                name,
                createdAt,
                ownerId,
                source,
                glAccount,
                segment,
                threshold,
                minimum,
                description,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
