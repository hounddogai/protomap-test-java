package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One distribution request, with what the planners need to act on it. */
public final class DistributionRequest {
    private String code;
    private final String label;
    private String segment;
    private final List<String> tags;
    private final int priority;
    private DistributionRequestStatus status;

    public DistributionRequest(
            String code,
            String label,
            String segment,
            List<String> tags,
            int priority,
            DistributionRequestStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.tags = tags;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getPriority() {
        return priority;
    }

    public DistributionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == DistributionRequestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution request", code);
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
        return (double) priority;
    }

    public DistributionRequest copy() {
        return new DistributionRequest(code, label, segment, tags, priority, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
