package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One fund draft, with what the planners need to act on it. */
public final class FundDraft {
    private String code;
    private final String title;
    private String ledgerCode;
    private final List<String> tags;
    private final String region;
    private final String channel;
    private final double score;
    private FundDraftStatus status;

    public FundDraft(
            String code,
            String title,
            String ledgerCode,
            List<String> tags,
            String region,
            String channel,
            double score,
            FundDraftStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
        this.region = region;
        this.channel = channel;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getRegion() {
        return region;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public FundDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FundDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FundDraftStatus.SCHEDULED || next == FundDraftStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == FundDraftStatus.COMPLETED || next == FundDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FundDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FundDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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
        return score;
    }

    public FundDraft copy() {
        return new FundDraft(code, title, ledgerCode, tags, region, channel, score, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
