package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A withholding ledger as the withholding team keeps it. */
public final class WithholdingLedger {
    private String code;
    private final String name;
    private String label;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private final boolean archived;
    private final double score;
    private WithholdingLedgerStatus status;

    public WithholdingLedger(
            String code,
            String name,
            String label,
            List<String> tags,
            Map<String, String> attributes,
            boolean archived,
            double score,
            WithholdingLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.tags = tags;
        this.attributes = attributes;
        this.archived = archived;
        this.score = score;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public WithholdingLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WithholdingLedgerStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == WithholdingLedgerStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return score;
    }

    public WithholdingLedger copy() {
        return new WithholdingLedger(code, name, label, tags, attributes, archived, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
