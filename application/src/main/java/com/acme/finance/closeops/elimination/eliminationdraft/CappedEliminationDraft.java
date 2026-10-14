package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.text.Text;

/** A capped elimination draft. Its code is unique within a tenant. */
public final class CappedEliminationDraft {
    private String code;
    private final String title;
    private String counterparty;
    private final double ceiling;
    private final double score;
    private String channel;
    private final double exposure;
    private CappedEliminationDraftStatus status;

    public CappedEliminationDraft(
            String code,
            String title,
            String counterparty,
            double ceiling,
            double score,
            String channel,
            double exposure,
            CappedEliminationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.ceiling = ceiling;
        this.score = score;
        this.channel = channel;
        this.exposure = exposure;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getScore() {
        return score;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getExposure() {
        return exposure;
    }

    public CappedEliminationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CappedEliminationDraftStatus status) {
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

    public boolean canMoveTo(CappedEliminationDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedEliminationDraftStatus.GRANTED || next == CappedEliminationDraftStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == CappedEliminationDraftStatus.REVOKED;
            }
            case REVOKED -> {
                return next == CappedEliminationDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedEliminationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped elimination draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((exposure + ceiling) * 100.0) / 100.0;
    }

    public CappedEliminationDraft copy() {
        return new CappedEliminationDraft(code, title, counterparty, ceiling, score, channel, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
