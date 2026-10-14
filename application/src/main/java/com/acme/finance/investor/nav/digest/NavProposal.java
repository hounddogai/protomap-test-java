package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;

/** A nav proposal as the nav team keeps it. */
public final class NavProposal {
    private final String code;
    private String title;
    private final double score;
    private int endsAt;
    private int valueDate;
    private int sequence;
    private final int updatedAt;
    private NavProposalStatus status;

    public NavProposal(
            String code,
            String title,
            double score,
            int endsAt,
            int valueDate,
            int sequence,
            int updatedAt,
            NavProposalStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.sequence = sequence;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public NavProposalStatus getStatus() {
        return status;
    }

    public void setStatus(NavProposalStatus status) {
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

    public boolean canMoveTo(NavProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavProposalStatus.REVOKED || next == NavProposalStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == NavProposalStatus.REVOKED || next == NavProposalStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == NavProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NavProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) sequence + (double) valueDate) * 100.0) / 100.0;
    }

    public NavProposal copy() {
        return new NavProposal(code, title, score, endsAt, valueDate, sequence, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
