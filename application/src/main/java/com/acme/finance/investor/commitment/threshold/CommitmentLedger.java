package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A commitment ledger as the commitment team keeps it. */
public final class CommitmentLedger {
    private String code;
    private String title;
    private final String name;
    private int revision;
    private final List<String> tags;
    private final double score;
    private CommitmentLedgerStatus status;

    public CommitmentLedger(
            String code,
            String title,
            String name,
            int revision,
            List<String> tags,
            double score,
            CommitmentLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.revision = revision;
        this.tags = tags;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getScore() {
        return score;
    }

    public CommitmentLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentLedgerStatus status) {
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

    public boolean canMoveTo(CommitmentLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CommitmentLedgerStatus.APPROVED || next == CommitmentLedgerStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == CommitmentLedgerStatus.REJECTED || next == CommitmentLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CommitmentLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CommitmentLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "commitment ledger", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round((score + (double) revision) * 100.0) / 100.0;
    }

    public CommitmentLedger copy() {
        return new CommitmentLedger(code, title, name, revision, tags, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
