package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One pending rating profile, with what the planners need to act on it. */
public final class PendingRatingProfile {
    private String code;
    private String name;
    private final List<String> tags;
    private String source;
    private final String title;
    private final double minimum;
    private PendingRatingProfileStatus status;

    public PendingRatingProfile(
            String code,
            String name,
            List<String> tags,
            String source,
            String title,
            double minimum,
            PendingRatingProfileStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.source = source;
        this.title = title;
        this.minimum = minimum;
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

    public List<String> getTags() {
        return tags;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public PendingRatingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRatingProfileStatus status) {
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

    public boolean canMoveTo(PendingRatingProfileStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingRatingProfileStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingRatingProfileStatus.DRAINING || next == PendingRatingProfileStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PendingRatingProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingRatingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending rating profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending rating profile", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return minimum;
    }

    public PendingRatingProfile copy() {
        return new PendingRatingProfile(code, name, tags, source, title, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
