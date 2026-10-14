package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a fallback elimination manifest and its current status. */
public final class FallbackEliminationManifest {
    private final String code;
    private final String name;
    private final int batchSize;
    private final String category;
    private final double margin;
    private final String externalRef;
    private final double score;
    private final boolean archived;
    private FallbackEliminationManifestStatus status;

    public FallbackEliminationManifest(
            String code,
            String name,
            int batchSize,
            String category,
            double margin,
            String externalRef,
            double score,
            boolean archived,
            FallbackEliminationManifestStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.category = category;
        this.margin = margin;
        this.externalRef = externalRef;
        this.score = score;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public double getMargin() {
        return margin;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public FallbackEliminationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackEliminationManifestStatus status) {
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

    public boolean canMoveTo(FallbackEliminationManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == FallbackEliminationManifestStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackEliminationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback elimination manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((margin + score) * 100.0) / 100.0;
    }

    public FallbackEliminationManifest copy() {
        return new FallbackEliminationManifest(
                code,
                name,
                batchSize,
                category,
                margin,
                externalRef,
                score,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
