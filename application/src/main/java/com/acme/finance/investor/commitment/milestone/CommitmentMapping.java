package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A commitment mapping as the commitment team keeps it. */
public final class CommitmentMapping {
    private final String code;
    private final String label;
    private String description;
    private int startsAt;
    private final List<String> tags;
    private final boolean active;
    private String source;
    private final String timezone;
    private final double score;
    private CommitmentMappingStatus status;

    public CommitmentMapping(
            String code,
            String label,
            String description,
            int startsAt,
            List<String> tags,
            boolean active,
            String source,
            String timezone,
            double score,
            CommitmentMappingStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.startsAt = startsAt;
        this.tags = tags;
        this.active = active;
        this.source = source;
        this.timezone = timezone;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isActive() {
        return active;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getScore() {
        return score;
    }

    public CommitmentMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentMappingStatus status) {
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

    public boolean canMoveTo(CommitmentMappingStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentMappingStatus.VALIDATED || next == CommitmentMappingStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CommitmentMappingStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == CommitmentMappingStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((score + (double) startsAt) * 100.0) / 100.0;
    }

    public CommitmentMapping copy() {
        return new CommitmentMapping(code, label, description, startsAt, tags, active, source, timezone, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
