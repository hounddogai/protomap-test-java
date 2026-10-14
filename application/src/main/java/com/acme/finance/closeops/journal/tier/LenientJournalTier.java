package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A lenient journal tier as the journal team keeps it. */
public final class LenientJournalTier {
    private final String code;
    private final String label;
    private int endsAt;
    private final List<String> tags;
    private final double interestRate;
    private LenientJournalTierStatus status;

    public LenientJournalTier(
            String code,
            String label,
            int endsAt,
            List<String> tags,
            double interestRate,
            LenientJournalTierStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.tags = tags;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public LenientJournalTierStatus getStatus() {
        return status;
    }

    public void setStatus(LenientJournalTierStatus status) {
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

    public boolean canMoveTo(LenientJournalTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LenientJournalTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientJournalTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient journal tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round(((double) endsAt - interestRate) * 100.0) / 100.0;
    }

    public LenientJournalTier copy() {
        return new LenientJournalTier(code, label, endsAt, tags, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
