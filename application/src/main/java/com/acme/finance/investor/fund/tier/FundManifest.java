package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a fund manifest and its current status. */
public final class FundManifest {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final String segment;
    private final int retries;
    private FundManifestStatus status;

    public FundManifest(
            String code,
            String label,
            List<String> tags,
            String segment,
            int retries,
            FundManifestStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.segment = segment;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSegment() {
        return segment;
    }

    public int getRetries() {
        return retries;
    }

    public FundManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FundManifestStatus status) {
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

    public boolean canMoveTo(FundManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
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

    public void moveTo(FundManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double measuredValue() {
        return (double) retries;
    }

    public FundManifest copy() {
        return new FundManifest(code, label, tags, segment, retries, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
