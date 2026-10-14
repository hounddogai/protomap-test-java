package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A fallback covenant assignment as the covenant team keeps it. */
public final class FallbackCovenantAssignment {
    private final String code;
    private String label;
    private final int windowDays;
    private String region;
    private int expiresAt;
    private final int sequence;
    private final String externalRef;
    private final double score;
    private final List<String> tags;
    private FallbackCovenantAssignmentStatus status;

    public FallbackCovenantAssignment(
            String code,
            String label,
            int windowDays,
            String region,
            int expiresAt,
            int sequence,
            String externalRef,
            double score,
            List<String> tags,
            FallbackCovenantAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.region = region;
        this.expiresAt = expiresAt;
        this.sequence = sequence;
        this.externalRef = externalRef;
        this.score = score;
        this.tags = tags;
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

    public int getWindowDays() {
        return windowDays;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getSequence() {
        return sequence;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public FallbackCovenantAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCovenantAssignmentStatus status) {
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

    public boolean canMoveTo(FallbackCovenantAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FallbackCovenantAssignmentStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FallbackCovenantAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCovenantAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback covenant assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback covenant assignment", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round(((double) windowDays - score) * 100.0) / 100.0;
    }

    public FallbackCovenantAssignment copy() {
        return new FallbackCovenantAssignment(
                code,
                label,
                windowDays,
                region,
                expiresAt,
                sequence,
                externalRef,
                score,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
