package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.text.Text;

/** One tax lot draft, with what the planners need to act on it. */
public final class TaxLotDraft {
    private final String code;
    private String name;
    private double score;
    private final String channel;
    private String source;
    private TaxLotDraftStatus status;

    public TaxLotDraft(
            String code,
            String name,
            double score,
            String channel,
            String source,
            TaxLotDraftStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.channel = channel;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getChannel() {
        return channel;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public TaxLotDraftStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotDraftStatus status) {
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

    public boolean canMoveTo(TaxLotDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public TaxLotDraft copy() {
        return new TaxLotDraft(code, name, score, channel, source, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
